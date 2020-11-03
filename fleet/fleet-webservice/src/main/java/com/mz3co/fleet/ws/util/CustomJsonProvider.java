package com.mz3co.fleet.ws.util;

import org.codehaus.jackson.jaxrs.JacksonJaxbJsonProvider;
import org.codehaus.jackson.map.AnnotationIntrospector;
import org.codehaus.jackson.map.ObjectMapper;
import org.codehaus.jackson.map.SerializationConfig;
import org.codehaus.jackson.map.introspect.JacksonAnnotationIntrospector;
import org.codehaus.jackson.xc.JaxbAnnotationIntrospector;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;

/**
 * 
 * @author TDJ
 * 
 */
@Component
public class CustomJsonProvider extends JacksonJaxbJsonProvider {


	public CustomJsonProvider() {
		super();
		ObjectMapper mapper = new ObjectMapper();
		
		mapper.configure(SerializationConfig.Feature.WRAP_ROOT_VALUE, false);
		mapper.setDateFormat(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"));
		
		// mapper.setSerializationInclusion(Inclusion.NON_EMPTY);
		this._mapperConfig.setMapper(mapper);
		// Jackson annotations and JAXB annotations both can be used,Jackson
		// Annotation have a precedence
		AnnotationIntrospector intr = new AnnotationIntrospector.Pair(
				new JacksonAnnotationIntrospector(),
				new JaxbAnnotationIntrospector());
		this._mapperConfig.getConfiguredMapper()
				.setAnnotationIntrospector(intr);
	}
}
