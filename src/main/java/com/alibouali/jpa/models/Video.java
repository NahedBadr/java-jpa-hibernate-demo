package com.alibouali.jpa.models;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@EqualsAndHashCode
@SuperBuilder
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@DiscriminatorValue("V")
@PrimaryKeyJoinColumn(name="video_id")
public class Video extends  Resources {


    private int length;
}
