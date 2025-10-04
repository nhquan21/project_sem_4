package com.cinema.movieservice.handler;

import java.util.Map;

public record ErrorResponse (int status,String error,String message){ }
