package dk.sdu.cbse.demo;

import dk.sdu.cbse.greeter.api.IGreeter;
import java.lang.module.Configuration;
import java.lang.module.ModuleDescriptor;
import java.lang.module.ModuleFinder;
import java.lang.module.ModuleReference;
import java.lang.module.ResolutionException;
import java.nio.file.Path;
import java.util.List;
import java.util.ServiceLoader;

public class Main {
    public static void main(String[] args) {
        System.out.println("Step 1: split package error");
        System.out.println("Attempting to load GreeterEN and GreeterDA into the same layer...");
        try {
            ModuleFinder finder = ModuleFinder.of(Path.of("plugins"));
            List<String> all = finder.findAll().stream()
                .map(ModuleReference::descriptor)
                .map(ModuleDescriptor::name)
                .toList();
            Configuration config = ModuleLayer.boot().configuration()
                .resolve(finder, ModuleFinder.of(), all);
            ModuleLayer.boot()
                .defineModulesWithOneLoader(config, ClassLoader.getSystemClassLoader());
            System.out.println("(no error thrown — unexpected)");
        } catch (ResolutionException | LayerInstantiationException e) {
            System.out.println("Caught " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        System.out.println();

        System.out.println("Step 2: load each in its own child layer");
        ModuleFinder pluginsFinder = ModuleFinder.of(Path.of("plugins"));

        Configuration configEN = ModuleLayer.boot().configuration()
            .resolve(pluginsFinder, ModuleFinder.of(), List.of("GreeterEN"));
        ModuleLayer layerEN = ModuleLayer.boot()
            .defineModulesWithOneLoader(configEN, ClassLoader.getSystemClassLoader());

        Configuration configDA = ModuleLayer.boot().configuration()
            .resolve(pluginsFinder, ModuleFinder.of(), List.of("GreeterDA"));
        ModuleLayer layerDA = ModuleLayer.boot()
            .defineModulesWithOneLoader(configDA, ClassLoader.getSystemClassLoader());

        for (IGreeter greeter : ServiceLoader.load(layerEN, IGreeter.class)) {
            System.out.println("layerEN: " + greeter.greet());
        }
        for (IGreeter greeter : ServiceLoader.load(layerDA, IGreeter.class)) {
            System.out.println("layerDA: " + greeter.greet());
        }
    }
}