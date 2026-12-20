
package neptune;

import neptune.modules.impl.Xray;
import neptune.modules.impl.TTAura;
import neptune.modules.impl.TrueTarget;
import neptune.modules.impl.Tracers;
import neptune.modules.impl.TileEntityESP;
import neptune.modules.impl.TargetStrafe;
import neptune.modules.impl.TargetHUD;
import neptune.modules.impl.TabGUI;
import neptune.modules.impl.Spammer;
import neptune.modules.impl.Strafe;
import neptune.modules.impl.Scaffold;
import neptune.modules.impl.SafeWalk;
import neptune.modules.impl.Reach;
import neptune.modules.impl.PIT;
import neptune.modules.impl.Phase;
import neptune.modules.impl.Nuker;
import neptune.modules.impl.NoWeb;
import neptune.modules.impl.NoHurtCam;
import neptune.modules.impl.NoFall;
import neptune.modules.impl.NightVision;
import neptune.modules.impl.MultiAura;
import neptune.modules.impl.MobAura;
import neptune.modules.impl.Mevlana;
import neptune.modules.impl.LucidFly;
import neptune.modules.impl.KillAura;
import neptune.modules.impl.InvManager;
import neptune.modules.impl.HUD;
import neptune.modules.impl.HitboxKiller;
import neptune.modules.impl.HighJump;
import neptune.modules.impl.GuiMove;
import neptune.modules.impl.Follow;
import neptune.modules.impl.FriendAdder;
import neptune.modules.impl.Fly;
import neptune.modules.impl.Flash;
import neptune.modules.impl.FastPlace;
import neptune.modules.impl.FastPacket;
import neptune.modules.impl.FastBreak;
import neptune.modules.impl.FakeRotation;
import neptune.modules.impl.FakeName;
import neptune.modules.impl.EntityESP;
import neptune.modules.impl.EditESP;
import neptune.modules.impl.DelayRemover;
import neptune.modules.impl.Criticals;
import neptune.modules.impl.ConfigMod;
import neptune.modules.impl.ClickGui;
import neptune.modules.impl.ChestStealer;
import neptune.modules.impl.ChestAura;
import neptune.modules.impl.Blink;
import neptune.modules.impl.BaseFucker;
import neptune.modules.impl.AutoWeb;
import neptune.modules.impl.AutoWalk;
import neptune.modules.impl.AutoSword;
import neptune.modules.impl.AutoJump;
import neptune.modules.impl.AutoFish;
import neptune.modules.impl.AutoDance;
import neptune.modules.impl.AutoBreak;
import neptune.modules.impl.AutoBlock;
import neptune.modules.impl.AutoArmor;
import neptune.modules.impl.AntiVoid;
import neptune.modules.impl.AntiKnockBack;
import neptune.modules.impl.AntiDebuff;
import neptune.modules.impl.AirJump;
import neptune.modules.impl.AimBot;
import neptune.modules.Module;
import net.minecraft.src.Config;

import java.net.URISyntaxException;

public class Neptune implements Runnable {
    public static String jarPath = "";
    public static long zkmParam = 0;


    public static /*native*/ Object load_jar(final String nativeStr0, final String nativeStr1) {
        return new Neptune();
    }

    public Neptune() {
        try {
            Neptune.jarPath = Neptune.class.getProtectionDomain().getCodeSource().getLocation().toURI().getPath();
            new Thread(this).start();
        } catch (URISyntaxException ex) {
        }
    }

    @Override
    public void run() {
        while (true) {
            try {
                while (Class.forName("net.minecraft.client.Minecraft") == null) {
                    Thread.sleep(10L);
                }
            } catch (Exception ex) {
                continue;
            }
            break;
        }
        while (true) {
            try {
                while (Config.getMinecraft() == null || Config.getMinecraft().timer == null) {
                    Thread.sleep(10L);
                }
                break;
            } catch (Exception ex2) {
            }
        }
        NeptuneTimer.initTimer();
        while (true) {
            try {
                while (Config.getMinecraft().thePlayer == null) {
                    Thread.sleep(100L);
                }
                break;
            } catch (Exception ex3) {
            }
        }
        Module.modules.add(new AimBot());
        Module.modules.add(new AirJump());
        Module.modules.add(new AntiDebuff());
        Module.modules.add(new AntiKnockBack());
        Module.modules.add(new AntiVoid());
        Module.modules.add(new AutoArmor());
        Module.modules.add(new AutoBlock());
        Module.modules.add(new AutoBreak());
        Module.modules.add(new AutoDance());
        Module.modules.add(new AutoFish());
        Module.modules.add(new AutoJump());
        Module.modules.add(new AutoSword());
        Module.modules.add(new AutoWalk());
        Module.modules.add(new AutoWeb());
        Module.modules.add(new BaseFucker());
        Module.modules.add(new Blink());
        Module.modules.add(new ChestAura());
        Module.modules.add(new ChestStealer());
        Module.modules.add(new ClickGui());
        Module.modules.add(new ConfigMod());
        Module.modules.add(new Criticals());
        Module.modules.add(new DelayRemover());
        Module.modules.add(new EditESP());
        Module.modules.add(new EntityESP());
        Module.modules.add(new FakeName());
        Module.modules.add(new FakeRotation());
        Module.modules.add(new FastBreak());
        Module.modules.add(new FastPacket());
        Module.modules.add(new FastPlace());
        Module.modules.add(new Flash());
        Module.modules.add(new Fly());
        Module.modules.add(new FriendAdder());
        Module.modules.add(new Follow());
        Module.modules.add(new GuiMove());
        Module.modules.add(new HighJump());
        Module.modules.add(new HitboxKiller());
        Module.modules.add(new HUD());
        Module.modules.add(new InvManager());
        Module.modules.add(new KillAura());
        Module.modules.add(new LucidFly());
        Module.modules.add(new Mevlana());
        Module.modules.add(new MobAura());
        Module.modules.add(new MultiAura());
        Module.modules.add(new NightVision());
        Module.modules.add(new NoFall());
        Module.modules.add(new NoHurtCam());
        Module.modules.add(new NoWeb());
        Module.modules.add(new Nuker());
        Module.modules.add(new Phase());
        Module.modules.add(new PIT());
        Module.modules.add(new Reach());
        Module.modules.add(new SafeWalk());
        Module.modules.add(new Scaffold());
        Module.modules.add(new Strafe());
        Module.modules.add(new Spammer());
        Module.modules.add(new TabGUI());
        Module.modules.add(new TargetHUD());
        Module.modules.add(new TargetStrafe());
        Module.modules.add(new TileEntityESP());
        Module.modules.add(new Tracers());
        Module.modules.add(new TrueTarget());
        Module.modules.add(new TTAura());
        Module.modules.add(new Xray());
        Utility.setInGameGUI(new NeptuneGUI(Utility.getInGameGUI()));
        final NeptuneItemRenderer neptuneItemRenderer = new NeptuneItemRenderer(Utility.getItemRenderer());
        Utility.setItemRenderer(neptuneItemRenderer);
        Utility.getEntityRenderer().itemRenderer = neptuneItemRenderer;
        Utility.setEffectRenderer(new NeptuneEffectRenderer(Utility.getEffectRenderer()));
        Utility.setPlayerController(new NeptunePlayerController(Utility.getPlayerController()));
    }
}
