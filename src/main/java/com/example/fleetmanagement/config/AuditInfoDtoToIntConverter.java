//package com.example.fleetmanagement.config;
//
//import org.modelmapper.Converter;
//import org.modelmapper.spi.MappingContext;
//import com.example.fleetmanagement.DTO.AuditInfoDto;
//
//import java.time.ZoneId;
//
//public class AuditInfoDtoToIntConverter implements Converter<AuditInfoDto, Long> {
//
////	@Override
////	public Integer convert(MappingContext<AuditInfoDto, Integer> context) {
////		AuditInfoDto source = context.getSource();
////
////		if (source != null && source.getCreatedAt() != null) {
////			return (int) source.getCreatedAt().toInstant().atZone(ZoneId.of("UTC")).toEpochSecond() * 1000;
////		}
////		return null;
////	}
//	 @Override
//	    public Long convert(MappingContext<AuditInfoDto, Long> context) {
//	        AuditInfoDto source = context.getSource();
//
//	        if (source != null && source.getCreatedAt() != null) {
//	            return source.getCreatedAt().toInstant().toEpochMilli();
//	        }
//	        return null;
//	    }
//}