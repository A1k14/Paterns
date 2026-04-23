package Flyweight;

import java.util.HashMap;
import java.util.Map;

public class ParticleFactory {
    private static Map<String, ParticleType> types = new HashMap<>();

    public static ParticleType getType(String color, String shape) {
        String key = color + "-" + shape;

        if (!types.containsKey(key)) {
            types.put(key, new ParticleType(color, shape));
        }

        return types.get(key);
    }
}
