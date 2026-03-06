package me.gv7.woodpecker.plugin;

import me.gv7.woodpecker.plugin.helpers.VcenterPasswordDecrypt;

import java.util.ArrayList;
import java.util.List;

/**
 * Helper插件信息配置
 */
public class HelperPluginInfo implements IHelperPlugin {

    public static IPluginHelper pluginHelper;

    @Override
    public void HelperPluginMain(IHelperPluginCallbacks callbacks) {
        // 设置插件基本信息
        callbacks.setHelperPluginName("vCenterESxi密码解密");
        callbacks.setHelperPluginVersion("1.0.0");
        callbacks.setHelperPluginAutor("aicoa");
        callbacks.setHelperPluginDescription("解密vCenter存储的ESXi主机密码\n" +
            "需要symkey.dat和password.enc文件\n\n" +
            "symkey.dat路径:\n" +
            "  Windows: C:\\ProgramData\\VMware\\vCenterServer\\cfg\\vmware-vpx\\ssl\\symkey.dat\n" +
            "  Linux: /etc/vmware-vpx/ssl/symkey.dat\n\n" +
            "password.enc获取命令:\n" +
            "  Windows: C:\\\"Program Files\"\\VMware\\\"vCenter Server\"\\vPostgres\\bin\\psql.exe -h 127.0.0.1 -p 5432 -U vc -d VCDB -c \"select ip_address,user_name,password from vpx_host;\" > password.enc\n" +
            "  Linux: /opt/vmware/vpostgres/9.3/bin/psql -h 127.0.0.1 -p 5432 -U vc -d VCDB -c \"select ip_address,user_name,password from vpx_host;\" > password.enc");

        // 保存helper供后续使用
        pluginHelper = callbacks.getPluginHelper();

        // 注册Helper模块
        List<IHelper> helpers = new ArrayList<>();
        helpers.add(new VcenterPasswordDecrypt());
        callbacks.registerHelper(helpers);
    }
}