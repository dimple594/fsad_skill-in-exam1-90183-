package com.klef.fsad.exam;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name="movie")

public class Movie
{
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)

 private int id;
 private String name;

 @Temporal(TemporalType.DATE)
 private Date releasedate;

 private String status;
 private double rating;

 public int getId() {
  return id;
 }

 public void setId(int id) {
  this.id = id;
 }

 public String getName() {
  return name;
 }

 public void setName(String name) {
  this.name = name;
 }

 public Date getReleasedate() {
  return releasedate;
 }

 public void setReleasedate(Date releasedate) {
  this.releasedate = releasedate;
 }

 public String getStatus() {
  return status;
 }

 public void setStatus(String status) {
  this.status = status;
 }

 public double getRating() {
  return rating;
 }

 public void setRating(double rating) {
  this.rating = rating;
 }
}