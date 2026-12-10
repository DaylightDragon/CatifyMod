package org.daylight.catify.common;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import net.minecraft.commands.suggestions.SerializableCustomSuggestion;
import net.minecraft.commands.suggestions.SuggestionContext;
import org.jspecify.annotations.NonNull;

public final class ClientListSuggestion implements SerializableCustomSuggestion {
    private final Collection<String> values;
    private final Type<ClientListSuggestion> type = SerializableCustomSuggestion.singletonType(this);

    public ClientListSuggestion(Collection<String> values) {
        this.values = values;
    }

    @Override
    public @NonNull CompletableFuture<Suggestions> generate(@NonNull CommandContext<? extends SuggestionContext> context, @NonNull SuggestionsBuilder builder) {
        return SuggestionContext.suggest(this.values, builder);
    }

    @Override
    public @NonNull Type<ClientListSuggestion> type() {
        return this.type;
    }
}
