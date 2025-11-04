package com.heathcliff.test.run;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.Optional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/runs")
public class RunController {

    private final RunRepository runRepository;

    public RunController(RunRepository runRepository){
        this.runRepository=runRepository;
    }
    //GET OR READ
    
        @GetMapping("")
        List<Run> findAll(){
            return runRepository.findAll();
        }

        
        Run findById(@PathVariable Integer Id){
            Optional<Run> run=runRepository.findById(Id);
            if(run.isEmpty()){
                throw new RunNotFound();
            }
            return run.get();
        }

        //CREATE
        @ResponseStatus(HttpStatus.CREATED)
        @PostMapping("")
        void create(@Valid @RequestBody Run run){
            runRepository.save(run);
        }
        
        //UPDATE
        @ResponseStatus(HttpStatus.NO_CONTENT)
        @PutMapping("/{Id}")
        void update(@RequestBody Run run,@PathVariable Integer Id){
            runRepository.save(run);
        }
        //DELETE
        @ResponseStatus(HttpStatus.ACCEPTED)
        @DeleteMapping("/{Id}")
        void delete(@PathVariable Integer Id){
                runRepository.delete(runRepository.findById(Id).get());;
        }

        @GetMapping("/location/{location}")
        List<Run>findByLocation(@PathVariable String location){
            return runRepository.findAllByLocation(location);
        }
        
}
