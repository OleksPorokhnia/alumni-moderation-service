package com.alex.project.utils;

import com.alex.project.dto.ProfileDto;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "cdi")
public interface ProfileMapper {

    @BeanMapping(nullValuePropertyMappingStrategy =
                NullValuePropertyMappingStrategy.IGNORE)
    void updateProfileFromDto(ProfileDto profileChangesDto, @MappingTarget ProfileDto profileDto);
}
