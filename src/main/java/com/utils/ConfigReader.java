package com.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static final Properties properties;

    // 💡 使用靜態區塊 (Static Block)，當這個類別被載入時，自動讀取檔案
    static {
        try {
            properties = new Properties();
            // 讀取 resources 資料夾底下的 config.properties
            FileInputStream file = new FileInputStream("src/main/resources/config.properties");
            properties.load(file);
            file.close();
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("❌ 找不到或無法讀取 config.properties 檔案！", e);
        }
    }

    // 💡 提供一個公開的方法，讓 BaseTest 傳入 Key 來取得 Value
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}
