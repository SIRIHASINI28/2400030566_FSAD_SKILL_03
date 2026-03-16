package com.example.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Query;

import com.example.entity.Product;
import com.example.util.HibernateUtil;

public class HQLQueries {

public static void main(String[] args) {

Session session = HibernateUtil.getSessionFactory().openSession();


// Sort price ASC
Query<Product> q1 = session.createQuery(
"FROM Product ORDER BY price ASC", Product.class);

System.out.println("Price Ascending");

for(Product p : q1.list())
{
System.out.println(p);
}


// Sort price DESC
Query<Product> q2 = session.createQuery(
"FROM Product ORDER BY price DESC", Product.class);

System.out.println("Price Descending");

for(Product p : q2.list())
{
System.out.println(p);
}


// Sort by quantity
Query<Product> q3 = session.createQuery(
"FROM Product ORDER BY quantity DESC", Product.class);

System.out.println("Quantity Highest First");

for(Product p : q3.list())
{
System.out.println(p);
}


// Pagination (first 3)
Query<Product> q4 = session.createQuery(
"FROM Product", Product.class);

q4.setFirstResult(0);
q4.setMaxResults(3);

System.out.println("First 3 Products");

for(Product p : q4.list())
{
System.out.println(p);
}


// Pagination (next 3)
Query<Product> q5 = session.createQuery(
"FROM Product", Product.class);

q5.setFirstResult(3);
q5.setMaxResults(3);

System.out.println("Next 3 Products");

for(Product p : q5.list())
{
System.out.println(p);
}
Object[] price = (Object[]) session.createQuery(
"select min(price), max(price) from Product").uniqueResult();

System.out.println("Minimum Price: " + price[0]);
System.out.println("Maximum Price: " + price[1]);
Long countQty = (Long) session.createQuery(
"select count(*) from Product where quantity > 0").uniqueResult();

System.out.println("Products with quantity > 0: " + countQty);
Long total = (Long) session.createQuery(
"select count(*) from Product").uniqueResult();

System.out.println("Total Products: " + total);
List<Object[]> group = session.createQuery(
"select description, count(*) from Product group by description").list();

System.out.println("Products Grouped By Description:");

for(Object obj[] : group)
{
    System.out.println(obj[0] + " : " + obj[1]);
}
Query<Product> range = session.createQuery(
"from Product where price between 500 and 20000", Product.class);

System.out.println("Products within Price Range:");

for(Product p : range.list())
{
    System.out.println(p);
}
Query<Product> likeStart = session.createQuery(
"from Product where name like 'M%'", Product.class);

System.out.println("Names starting with M:");

for(Product p : likeStart.list())
{
    System.out.println(p);
}
Query<Product> likeEnd = session.createQuery(
"from Product where name like '%e'", Product.class);

System.out.println("Names ending with e:");

for(Product p : likeEnd.list())
{
    System.out.println(p);
}
Query<Product> likePattern = session.createQuery(
"from Product where name like '%top%'", Product.class);

System.out.println("Names containing 'top':");

for(Product p : likePattern.list())
{
    System.out.println(p);
}
Query<Product> lengthQuery = session.createQuery(
"from Product where length(name) = 5", Product.class);

System.out.println("Names with length 5:");

for(Product p : lengthQuery.list())
{
    System.out.println(p);
}

session.close();

}

}