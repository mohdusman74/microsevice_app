package com.ratingService.ratingService.entities;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Document("user_rating")
public class Rating  {
    @Id
    private int ratingId;
    private int userId;
    private int hotelId;
    private int rating;
    private String feedback;
}
