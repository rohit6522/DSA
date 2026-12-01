select s.product_id,
f.first_year,
s.quantity,
s.price
from Sales s join( 
select product_id, min(year) as first_year from Sales group by product_id) 
f  on s.product_id = f.product_id and s.year = f.first_year;