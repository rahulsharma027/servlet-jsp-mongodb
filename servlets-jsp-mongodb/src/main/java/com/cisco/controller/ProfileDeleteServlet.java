package com.cisco.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import org.bson.types.ObjectId;

import com.cisco.beans.Profile;
import com.cisco.dao.MongoDBUtil;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.result.DeleteResult;

@WebServlet("/ProfileDeleteServlet")
public class ProfileDeleteServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idStr = request.getParameter("id");
        long delCount = 0;
        try {
            ObjectId id = new ObjectId(idStr);
            MongoDatabase database = MongoDBUtil.getDatabase();
            MongoCollection<Profile> collection = database.getCollection("profiles", Profile.class);
            DeleteResult del_profile = collection.deleteOne(Filters.eq("_id", id));
            delCount = del_profile.getDeletedCount();
            
        } catch (Exception e) {
            System.err.println("Invalid ObjectId format: " + idStr);
            e.printStackTrace();
        } 
        request.setAttribute("del_count", delCount);
        request.setAttribute("deletedId", idStr);
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("delete-success.jsp");
        dispatcher.forward(request, response);
    }
}