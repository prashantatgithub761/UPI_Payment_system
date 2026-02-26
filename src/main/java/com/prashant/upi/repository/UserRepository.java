package com.prashant.upi.repository;
import java.util.Collection;
import com.prashant.upi.model.User;

import java.util.HashMap;
import java.util.Map;

public class UserRepository {

    private Map<String, User> users = new HashMap<>();

    public void save(User user) {
        users.put(user.getUpiId(), user);
    }
    public Collection<User> getAllUsers() {
        return users.values();
    }

    public User findByUpiId(String upiId) {
        return users.get(upiId);
    }
}