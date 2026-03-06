# vCenter Password Decrypt Plugin for Woodpecker

vCenter ESXi主机密码解密辅助插件，用于解密vCenter数据库中存储的ESXi主机密码。

## 功能

- 解密vCenter存储的ESXi主机密码
- 支持文件输入和直接粘贴内容
- 自动解析psql查询结果格式
- 支持Windows和Linux系统

## 安装

```bash
cd vhost-password-decrypt-woopecker
mvn clean package
```

将生成的JAR文件复制到Woodpecker的plugins目录。

## 使用方法

### 1. 获取symkey.dat文件

symkey.dat包含解密密钥：

**Windows路径:**
```
C:\ProgramData\VMware\vCenterServer\cfg\vmware-vpx\ssl\symkey.dat
```

**Linux路径:**
```
/etc/vmware-vpx/ssl/symkey.dat
```

### 2. 获取加密密码

通过psql查询vCenter数据库获取加密密码：

**Windows:**
```cmd
"C:\Program Files\VMware\vCenter Server\vPostgres\bin\psql.exe" -h 127.0.0.1 -p 5432 -U vc -d VCDB -c "select ip_address,user_name,password from vpx_host;" > password.enc
```

**Linux:**
```bash
/opt/vmware/vpostgres/9.3/bin/psql -h 127.0.0.1 -p 5432 -U vc -d VCDB -c "select ip_address,user_name,password from vpx_host;" > password.enc
```

### 3. 解密

在Woodpecker的Helper模块中选择"vCenter密码解密"：
- 填入symkey.dat文件路径，或直接粘贴密钥内容
- 填入password.enc文件路径，或直接粘贴加密密码内容
- 点击执行解密

## 解密原理

```
1. 读取symkey.dat获取密钥
2. 解析password.enc获取加密密码（base64编码）
3. Base64解码 → 提取前16字节作为IV
4. AES-128-CBC解密
5. PKCS7 Unpadding得到明文密码
```

## 输入格式支持

插件支持两种输入格式：

**psql查询结果格式:**
```
  ip_address  | user_name | password
--------------+-----------+-------------------------------------------------------------------------------------------
 10.51.0.2    | vpxuser   | *nb2syvE/3XLETXhi9W2h/BzH/VaZ+wOmLX4niS0N+Mk7+N98ugfmGwWqns89kQ2li+QxGbrbSM36kW1XfxOIoA==
```

**纯base64格式:**
```
*nb2syvE/3XLETXhi9W2h/BzH/VaZ+wOmLX4niS0N+Mk7+N98ugfmGwWqns89kQ2li+QxGbrbSM36kW1XfxOIoA==
```

## 免责声明

本工具仅供授权的安全测试使用。未经授权使用本工具对他人系统进行测试是非法的。