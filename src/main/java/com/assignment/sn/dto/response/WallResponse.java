package com.assignment.sn.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class WallResponse {

    @JsonProperty("text")
    private String text;

    @JsonProperty("postedOn")
    private String postedOn;

    @JsonProperty("userFullName")
    private String userFullName;

    @JsonProperty("likeCount")
    private String likeCount;
}
