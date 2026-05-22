module Map {
    requires Common;
    requires java.desktop;
    provides dk.sdu.cbse.common.services.MapService with dk.sdu.cbse.map.SpaceMap;
}
