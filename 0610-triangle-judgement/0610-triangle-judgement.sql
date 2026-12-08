SELECT x,y,z ,
    CASE
        WHEN 
        x+y > z
        and x+z > y
        and z+y > x
        then 'Yes'
        else 'No'
    end as triangle from Triangle;