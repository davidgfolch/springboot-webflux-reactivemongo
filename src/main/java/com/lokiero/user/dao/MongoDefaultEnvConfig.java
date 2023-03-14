package com.lokiero.user.dao;

import com.mongodb.reactivestreams.client.MongoClient;
import com.mongodb.reactivestreams.client.MongoClients;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.data.mongodb.config.AbstractReactiveMongoConfiguration;

@Configuration
@Profile("!testcontainers")
public class MongoDefaultEnvConfig extends AbstractReactiveMongoConfiguration {

    @Override
    protected String getDatabaseName() {
        return "local";
    }

    @Override
    public MongoClient reactiveMongoClient() {
        return MongoClients.create("mongodb://root:example@localhost:27017/test");
    }

}


