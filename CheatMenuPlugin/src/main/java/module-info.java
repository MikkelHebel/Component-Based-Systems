module CheatMenuPlugin {
    requires Common;
    requires javafx.controls;
    requires javafx.graphics;
    provides dk.sdu.cbse.common.services.IGamePluginService with dk.sdu.cbse.cheatmenu.CheatMenuPlugin;
    provides dk.sdu.cbse.common.services.IEntityProcessingService with dk.sdu.cbse.cheatmenu.CheatMenuPlugin;
}
