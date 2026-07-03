package com.example.learn.mapper;

import com.example.learn.entity.Source;
import com.example.learn.entity.Target;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface Converter {

    Converter INSTANCE = Mappers.getMapper(Converter.class);

    @Mapping(source = "id", target = "count")
    @Mapping(source = "name", target = "username")
    Target convert(Source source);

}
