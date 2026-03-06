package me.gv7.woodpecker.plugin;

/**
 * Woodpecker插件入口
 * vCenter密码解密辅助插件
 */
public class WoodpeckerPluginManager implements IPluginManager {

    @Override
    public void registerPluginManagerCallbacks(IPluginManagerCallbacks callbacks) {
        // 注册Helper辅助插件
        callbacks.registerHelperPlugin(new HelperPluginInfo());
    }
}