package dk.sdu.cbse.greeting;

import dk.sdu.cbse.greeter.api.IGreeter;

public class Greeter implements IGreeter {
    @Override
    public String greet() {
        return "Hello!";
    }
}