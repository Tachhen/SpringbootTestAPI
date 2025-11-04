package com.heathcliff.test.run;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

import javax.annotation.processing.SupportedSourceVersion;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.jdbc.core.RowCallbackHandler;

public record Run(
   @Id
   Integer id,
   @NotEmpty
   String title,
   LocalDateTime startedOn,
   LocalDateTime completedOn,
   Integer miles,
   @Positive
   Location location,
   @Version
   Integer version
   
) {
    public static final RowCallbackHandler Class = null;

    public Run{
        if(!completedOn.isAfter(startedOn)){
            throw new IllegalArgumentException("Completed on Should be after Started on");
        }
    }
}
