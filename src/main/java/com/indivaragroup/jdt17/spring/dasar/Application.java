package com.indivaragroup.jdt17.spring.dasar;

import com.indivaragroup.jdt17.spring.dasar.exam.DistribusiService;
import com.indivaragroup.jdt17.spring.dasar.exam.configuration.DistribusiConfiguration;
import com.indivaragroup.jdt17.spring.dasar.exam.configuration.GudangConfiguration;
import com.indivaragroup.jdt17.spring.dasar.exam.configuration.SalesConfiguration;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
//		var context = new AnnotationConfigApplicationContext(
//				JDTConfiguration.class
//		);
//
//		System.out.println(context.getBean("getInitialConfiguration"));
//		context.close();
//
//		//Example Singleton
//
//		var db1 = DatabaseConfiguration.getInstance();
//		var db2 = DatabaseConfiguration.getInstance();
//
//		System.out.println("database - 1 ===" + db1);
//		System.out.println("database - 2 ===" + db2);
//
//		//Example Bean
//		var contextBean = new AnnotationConfigApplicationContext(
//				BeanConfiguration.class
//		);
//		HelloDTO foo = contextBean.getBean(HelloDTO.class);
//		System.out.println(foo);
//
//		contextBean.close();
//
//		var contextBeanWorld = new AnnotationConfigApplicationContext(
//				BeanConfiguration.class
//		);
//		WorldDTO worldDTO = contextBeanWorld.getBean(WorldDTO.class);
//		System.out.println(worldDTO);
//
//		contextBean.close();
//
//		SpringApplication.run(Application.class, args);
//
//		var contextDuplicateBean = new AnnotationConfigApplicationContext(
//				DuplicateBeanConfiguration.class
//		);
//
//		HelloDTO foo1 = contextDuplicateBean.getBean("helloDTO", HelloDTO.class);
//		HelloDTO foo2 = contextDuplicateBean.getBean("helloDTO2", HelloDTO.class);
//		System.out.println(foo1);
//		System.out.println(foo2);
//		context.close();
//
//		//bean primary
//		var contextPrimaryBean = new AnnotationConfigApplicationContext(
//				PrimaryBeanConfiguration.class
//		);
//
//		WorldDTO worldDTO1 = contextPrimaryBean.getBean("world1", WorldDTO.class);
//		System.out.println(worldDTO1);
//		contextPrimaryBean.close();
//
//		//Bean name
//		var contextBeanName = new AnnotationConfigApplicationContext(
//				BeanConfiguration.class
//		);
//		HelloDTO helloDTO = contextBeanName.getBean("fooBean", HelloDTO.class);
//		System.out.println("fooBean : " + helloDTO);
//		contextBeanName.close();
//
//		// Dependency Injection
//		var contextHelloWorldInjection = new AnnotationConfigApplicationContext(
//				HelloWorldWithInjection.class
//		);
//
//		HelloInjection helloInjection = new HelloInjection();
//		WorldInjection worldInjection = new WorldInjection();
//		HelloWorldInjection helloWorldInjection = new HelloWorldInjection(helloInjection, worldInjection);
//
//		HelloWorldWithInjection helloWorldWithInjection = contextHelloWorldInjection.getBean(HelloWorldWithInjection.class);
//		//System.out.println(helloWorldWithInjection.helloWorldInjection());
//		contextHelloWorldInjection.close();
//
//		// Depends On Config
//		var dependOnBeans = new AnnotationConfigApplicationContext(
//				DependsOnConfiguration.class
//		);
//
//		HelloDTO helloDTO1 = dependOnBeans.getBean("helloDTO", HelloDTO.class);
//		WorldDTO worldDTO2 = dependOnBeans.getBean("worldDTO", WorldDTO.class);
//		System.out.println("Call The Depends On : " + helloDTO1);
//		System.out.println("Call The Depends On : " + worldDTO2);
//		dependOnBeans.close();

		var context = new AnnotationConfigApplicationContext(
				GudangConfiguration.class,
				SalesConfiguration.class,
				DistribusiConfiguration.class
		);

		DistribusiService distribusiService = context.getBean(DistribusiService.class);
		distribusiService.distribusiBarang();

		SpringApplication.run(Application.class, args);
	}
}
