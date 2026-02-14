package com.assignment.sn.dto.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PostRequest {

    @JsonProperty("userId")
    private Integer userId;

    @JsonProperty("text")
    private String text;

    @JsonProperty("visibility")
    private String visibility;

}
