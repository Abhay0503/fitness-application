package com.project.fitness.config;

import org.hibernate.cfg.AvailableSettings;
import org.hibernate.type.format.AbstractJsonFormatMapper;
import org.hibernate.type.descriptor.WrapperOptions;
import org.hibernate.type.descriptor.java.JavaType;
import org.springframework.boot.hibernate.autoconfigure.HibernatePropertiesCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tools.jackson.core.JsonGenerator;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.lang.reflect.Type;

@Configuration
public class HibernateConfig {

    @Bean
    public HibernatePropertiesCustomizer jsonFormatMapperCustomizer(JsonMapper jsonMapper) {
        return properties -> properties.put(
                AvailableSettings.JSON_FORMAT_MAPPER,
                new AbstractJsonFormatMapper() {
                    @Override
                    public <T> void writeToTarget(T value, JavaType<T> javaType, Object target, WrapperOptions options) throws IOException {
                        jsonMapper.writerFor(jsonMapper.constructType(javaType.getJavaType()))
                                .writeValue((JsonGenerator) target, value);
                    }

                    @Override
                    public <T> T readFromSource(JavaType<T> javaType, Object source, WrapperOptions options) throws IOException {
                        return jsonMapper.readValue(
                                (JsonParser) source,
                                jsonMapper.constructType(javaType.getJavaType())
                        );
                    }

                    @Override
                    public boolean supportsSourceType(Class<?> sourceType) {
                        return JsonParser.class.isAssignableFrom(sourceType);
                    }

                    @Override
                    public boolean supportsTargetType(Class<?> targetType) {
                        return JsonGenerator.class.isAssignableFrom(targetType);
                    }

                    @Override
                    public <T> T fromString(CharSequence charSequence, Type type) {
                        return jsonMapper.readValue(
                                charSequence.toString(),
                                jsonMapper.constructType(type)
                        );
                    }

                    @Override
                    public <T> String toString(T value, Type type) {
                        return jsonMapper.writerFor(jsonMapper.constructType(type))
                                .writeValueAsString(value);
                    }
                }
        );
    }
}
