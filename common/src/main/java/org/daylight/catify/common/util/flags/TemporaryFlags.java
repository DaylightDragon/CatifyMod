package org.daylight.catify.common.util.flags;

public class TemporaryFlags {
    public static final ThreadFlag<Boolean> CURRENTLY_RENDERING_SCREEN = new ThreadFlag<>();
//    public static final ThreadFlag<Boolean> CURRENTLY_RENDERING_SCREEN_MAIN = new ThreadFlag<>();
    public static final ThreadFlag<Boolean> CURRENTLY_EXTRACTING_INVENTORY_PLAYER = new ThreadFlag<>();
}
