module Core {
    requires Common;
    requires javafx.graphics;
    requires javafx.controls;
    requires spring.context;
    opens dk.sdu.cbse to javafx.graphics, spring.beans, spring.core, spring.context;
}