package com.msti.module.impl;

import com.msti.gui.AccountScreen;
import com.msti.module.Category;
import com.msti.module.Module;
import net.minecraft.client.Minecraft;

public class AccountModule extends Module {
    public AccountModule() { super("Accounts", Category.ACCOUNT); }

    @Override
    public void click() { Minecraft.getInstance().setScreen(new AccountScreen()); }
}
