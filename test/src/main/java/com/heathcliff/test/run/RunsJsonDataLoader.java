package com.heathcliff.test.run;
import java.io.IOException;
import java.io.InputStream;
import javax.management.RuntimeErrorException;
import org.hibernate.validator.internal.util.logging.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import ch.qos.logback.classic.Logger;

@Component
public class RunsJsonDataLoader implements CommandLineRunner{
          //  public static final Logger log=LoggerFactory.getLogger(RunsJsonDataLoader.class);
            private final JdbcClientRunRepository runRepository;
            private final ObjectMapper objectMapper;
            
            public RunsJsonDataLoader(JdbcClientRunRepository runRepository,ObjectMapper objectMapper){
                this.runRepository=runRepository;
                this.objectMapper=objectMapper;
            } 


            @Override
            public void run(String ... args) throws Exception{
                    if(runRepository.count()==0){
                        try(InputStream inputStream=TypeReference.class.getResourceAsStream("/data/runs.json")){
                            Runs allRuns=objectMapper.readValue(inputStream,Runs.class);
                         //   log.info("Reading {} from json data    and saving to in memory  collection.",allRuns.runs().size());
                            runRepository.saveAll(allRuns.runs());
                        }
                        catch(IOException e){
                            throw new RuntimeException("Failed to read json");
                        }
                    }
            }   
}
