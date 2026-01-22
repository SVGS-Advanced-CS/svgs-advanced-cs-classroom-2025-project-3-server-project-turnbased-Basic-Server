package com.svgs.gameLogic;

import java.util.ArrayList;
import java.util.HashMap;

import com.svgs.model.Game;
import com.svgs.model.User;

public class Manager {
    private static ArrayList<User> users = new ArrayList<>();
    private static HashMap<String, Game> games = new HashMap<>();
    public static User createUser() {
        String uid = Helper.generateUid(8);
        while (uidNotUnique(uid)) {
            uid = Helper.generateUid(8);
        }
        String name = Helper.generateName();
        while (nameNotUnique(name)) {
            name = Helper.generateName();
        }
        User result = new User(uid, name);
        users.add(result);
        return result;
    }
    public static String createGame() {
        String gid = Helper.generateUid(4);
        games.put(gid, Helper.generateGame());
        return gid;
    }

    private static boolean uidNotUnique(String uid) {
        User[] arr = users.stream().filter(u -> u.getUid().equals(uid)).toArray(User[]::new);
        if (arr.length != 0) return true;
        return false;
    }
    private static boolean nameNotUnique(String name) {
        User[] arr = users.stream().filter(u -> u.getName().equals(name)).toArray(User[]::new);
        if (arr.length != 0) return true;
        return false;
    }
}
