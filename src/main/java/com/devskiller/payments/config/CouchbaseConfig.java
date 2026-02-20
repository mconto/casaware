package com.devskiller.payments.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.couchbase.config.AbstractCouchbaseConfiguration;

@Configuration
public class CouchbaseConfig extends AbstractCouchbaseConfiguration {

    @Override
    public String getConnectionString() {
        return "couchbase://couchbase";
    }

    @Override
    public String getUserName() {
        return "test";
    }

    @Override
    public String getPassword() {
        return "test123";
    }

    @Override
    public String getBucketName() {
        return "test";
    }

    @Override
    protected boolean autoIndexCreation() {
        return true;
    }
}
