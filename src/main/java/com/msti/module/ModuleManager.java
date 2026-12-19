package com.msti.module;

import com.msti.module.impl.AccountModule;
import com.msti.module.impl.Animations;
import com.msti.module.impl.Arrows;
import com.msti.module.impl.CustomWorld;
import com.msti.module.impl.Fly;
import com.msti.module.impl.Stretch;
import com.msti.module.impl.TriggerBot;
import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    public final List<Module> all = new ArrayList<>();

    public ModuleManager() {
        all.add(new TriggerBot());
        all.add(new Fly());
        all.add(new Arrows());
        all.add(new CustomWorld());
        all.add(new Animations());
        all.add(new Stretch());
        all.add(new AccountModule());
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
