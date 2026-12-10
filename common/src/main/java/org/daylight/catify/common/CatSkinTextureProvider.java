package org.daylight.catify.common;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.textures.AddressMode;
import com.mojang.renderpearl.api.textures.FilterMode;
import com.mojang.renderpearl.api.textures.GpuSampler;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

import net.minecraft.client.renderer.texture.TextureProvider;
import net.minecraft.client.renderer.texture.TextureResources;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class CatSkinTextureProvider implements TextureProvider<CatSkinTextureProvider.ImageState, TextureResources> {
    private final Path filePath;

    public CatSkinTextureProvider(Path filePath) {
        this.filePath = filePath;
    }

    // 1. Читаем PNG с диска в NativeImage (не закрываем его здесь — закроется в close() / после createTexture)
    @Override
    public @NonNull ImageState prepareState(@NonNull ResourceManager resourceManager, @NonNull Identifier identifier) throws IOException {
        if (!Files.exists(this.filePath)) {
            return new ImageState(null);
        }
        try (InputStream in = new FileInputStream(this.filePath.toFile())) {
            NativeImage image = NativeImage.read(in);
            return new ImageState(image);
        }
    }

    // 2. Что вернуть, если файла нет или prepareState упал с ошибкой
    @Override
    public @NonNull ImageState missingState() {
        return new ImageState(null);
    }

    // 3. Собираем TextureResources из NativeImage (логика взята из TextureProvider2d.createTexture)
    @Override
    public @NonNull TextureResources createTexture(ImageState state, Identifier identifier) {
        if (state.image == null) {
            // Либо бросьте исключение/верните missing, если так принято в вашем TextureResources
            throw new IllegalStateException("Missing custom texture image for " + identifier);
        }
        GpuSampler sampler = RenderSystem.getSamplerCache().getSampler(
                AddressMode.REPEAT,
                AddressMode.REPEAT,
                FilterMode.NEAREST,
                FilterMode.NEAREST,
                false
        );
        Objects.requireNonNull(identifier);
        // Передаём владение картинкой в TextureResources (если ваш TextureResources не закрывает image сам — проверьте его метод close())
        NativeImage img = state.image;
        state.image = null;
        return TextureResources.from2dImage(identifier::toString, img, sampler);
    }

    @Override
    public void dumpContents(@NonNull Identifier identifier, @NonNull Path outputDirectory, TextureResources texture) {
        texture.dumpContents(identifier, outputDirectory);
    }

    @Override
    public void releaseTexture(TextureResources texture) {
        texture.close();
    }

    public static final class ImageState implements TextureProvider.IntermediaryResources {
        private @Nullable NativeImage image;

        public ImageState(@Nullable NativeImage image) {
            this.image = image;
        }

        @Override
        public void close() {
            if (this.image != null) {
                this.image.close();
                this.image = null;
            }
        }
    }
}
