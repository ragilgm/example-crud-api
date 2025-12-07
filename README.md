    @Query("Select User u where u.age>:minAge and u.age<:maxAge")
    User findByAge(@Param("minAge") Integer minAge ,@Param("maxAge")  Integer maxAge);
