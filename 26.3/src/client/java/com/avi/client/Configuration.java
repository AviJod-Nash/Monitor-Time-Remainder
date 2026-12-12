package com.avi.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import org.apache.commons.lang3.ObjectUtils;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Configuration {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private static final File CFG_FILE = new File("config/mtr.json");

    public static long GAME_TIME = 120;
    public static long BREAK_TIME = 15;

    public static void loadConfig() {
        if (!CFG_FILE.exists()) {
            saveConfig();
            return;
        }

        try (FileReader reader = new FileReader(CFG_FILE)){
            ClientConfigData data = GSON.fromJson(reader, ClientConfigData.class);
            if (data != null) {
                if (data.gameTime >= 5) {
                    GAME_TIME = data.gameTime;
                }
                if (data.breakTime >= 1) {
                    BREAK_TIME = data.breakTime;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void saveConfig() {
        ClientConfigData data = new ClientConfigData();
        data.gameTime = GAME_TIME;
        data.breakTime = BREAK_TIME;

        try (FileWriter writer = new FileWriter(CFG_FILE)) {
            CFG_FILE.getParentFile().mkdirs();
            GSON.toJson(data, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static class ClientConfigData {
        long gameTime = 120;
        long breakTime = 15;
    }
}
