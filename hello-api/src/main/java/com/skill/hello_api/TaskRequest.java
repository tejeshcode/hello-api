package com.skill.hello_api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TaskRequest(
      @NotBlank(message = "Title must not be blank")
      @Size(max=100,message="Title must be at most 100 characters")
      String title,boolean done){}

