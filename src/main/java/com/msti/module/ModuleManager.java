package com.msti.module;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    public final List<Module> all = new ArrayList<>();

    public ModuleManager() {
        // сюда в следующих частях добавим TriggerBot, Arrows и остальное
    }

    public List<Module> in(Category c) {
        List<Module> out = new ArrayList<>();
        for (Module m : all) if (m.category == c) out.add(m);
        return out;
    }

    public void tick() {
        for (Module m : all) if (m.isEnabled()) m.onTick();
    }
}
