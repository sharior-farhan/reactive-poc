package com.farhan.reactive.dao;

import com.farhan.reactive.entity.User;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.Key;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;

import java.util.UUID;

public class UserService {
    private final DynamoDbTable<User> userTable;

    public UserService(DynamoDbEnhancedClient enhancedClient) {
        this.userTable = enhancedClient.table("users", TableSchema.fromBean(User.class));
    }

    public void save(User user) {
        userTable.putItem(user);
    }

    public User findById(UUID id) {
        Key key = Key.builder().partitionValue(id.toString()).build();
        return userTable.getItem(r -> r.key(key));
    }

    public void delete(UUID id) {
        Key key = Key.builder().partitionValue(id.toString()).build();
        userTable.deleteItem(r -> r.key(key));
    }
}
