module GreeterEN {
    requires GreeterAPI;
    exports dk.sdu.cbse.greeting;
    provides dk.sdu.cbse.greeter.api.IGreeter with dk.sdu.cbse.greeting.Greeter;
}