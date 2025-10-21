package com.farhan.reactive.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.AwsCredentialsProvider;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;


@Configuration
public class DynamoDbConfig {

    @Bean
    public AwsCredentialsProvider awsCredentialsProvider() {
        // Example credentials — replace with secure credential handling.
        AwsBasicCredentials awsCreds = AwsBasicCredentials.create(
                System.getenv("AWS_ACCESS_KEY_ID"),
                System.getenv("AWS_SECRET_ACCESS_KEY")
        );
        return StaticCredentialsProvider.create(awsCreds);
    }

    @Bean
    public DynamoDbClient dynamoDbClient(Region region, AwsCredentialsProvider creds) {
        return DynamoDbClient.builder()
                .region(region)
                .credentialsProvider(creds)
                .build();
    }

    @Bean
    public DynamoDbEnhancedClient enhancedClient(DynamoDbClient client) {
        return DynamoDbEnhancedClient.builder()
                .dynamoDbClient(client)
                .build();
    }


    @Bean
    public Region region() {
        String regionName = System.getenv().getOrDefault("AWS_REGION", "ap-south-1");
        return Region.of(regionName);
    }
}
