package com.lastma.services;

import com.lastma.data.models.Officer;
import java.util.ArrayList;

public interface OfficerService {
    Officer save(Officer officer);
    Officer registerOfficer(Officer officer);
    Officer findById(int id);
    Officer findOfficerById(int id);
    Officer findByBadgeNumber(String badgeNumber);
    Officer findOfficerByBadgeNumber(String badgeNumber);
    ArrayList findAll();
    ArrayList findAllOfficers();
    public long count();
    public void deleteById(int id);
    public void delete(Officer officer);
    public void deleteAll();
    public boolean existsById(int id);
}
