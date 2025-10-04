package com.cinema.userservice.handler;

import java.util.Map;

public record ErrorResponse (Map<String, String> errors){

}
