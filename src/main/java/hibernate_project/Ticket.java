package hibernate_project;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name="ticket")
public class Ticket
{

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;

private String name;

@Temporal(TemporalType.DATE)
private Date date;

private String status;

private String source;
private String destination;

public Ticket() {}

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

public Date getDate() {
return date;
}

public void setDate(Date date) {
this.date = date;
}

public String getStatus() {
return status;
}

public void setStatus(String status) {
this.status = status;
}

public String getSource() {
return source;
}

public void setSource(String source) {
this.source = source;
}

public String getDestination() {
return destination;
}

public void setDestination(String destination) {
this.destination = destination;
}
}