package com.alex.project.dto;


import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = ProfileChangesDto.class, name = "PROFILE"),
        @JsonSubTypes.Type(value = PostChangesDto.class, name = "POST")
})
public interface ChangesDto {
}
