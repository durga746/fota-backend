//package com.example.fleetmanagement.config;
//
//import org.modelmapper.Converter;
//import org.modelmapper.ModelMapper;
//import org.modelmapper.spi.MappingContext;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import com.example.fleetmanagement.DTO.AuditInfoDto;
//
//import java.util.Date;
//
//@Configuration
//public class ModelMapperConfig {
//
//    @Bean
//    public ModelMapper modelMapper() {
//        ModelMapper modelMapper = new ModelMapper();
//
//        // Convert Date to Long directly
//        Converter<Date, Long> dateToLongConverter = new Converter<Date, Long>() {
//            @Override
//            public Long convert(MappingContext<Date, Long> context) {
//                return context.getSource().toInstant().toEpochMilli();
//            }
//        };
//        modelMapper.addConverter(dateToLongConverter);
//
//        // Register AuditInfoDtoToIntConverter
//        Converter<AuditInfoDto, Long> auditInfoConverter = new Converter<AuditInfoDto, Long>() {
//            @Override
//            public Long convert(MappingContext<AuditInfoDto, Long> context) {
//                AuditInfoDto source = context.getSource();
//
//                if (source != null && source.getCreatedAt() != null) {
//                    return source.getCreatedAt().toInstant().toEpochMilli();
//                }
//                return null;
//            }
//        };
//        modelMapper.addConverter(auditInfoConverter);
//
//        return modelMapper;
//    }
//    @Bean
//    public AuditInfoDtoToIntConverter auditInfoDtoToIntConverter() {
//        return new AuditInfoDtoToIntConverter();
//    }
//}
