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
import com.cisco.dao.ProfileDao;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import com.mongodb.client.result.UpdateResult;

/**
 * Servlet implementation class ProfileUpdateServlet
 */
@WebServlet("/ProfileUpdateServlet")
public class ProfileUpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String idStr = request.getParameter("id");
		long phone = Long.parseLong(request.getParameter("phone"));
		Profile up_profile = null;
		try {
			ObjectId id = new ObjectId(idStr);
			ProfileDao dao = new ProfileDao();
            MongoDatabase database = MongoDBUtil.getDatabase();
            MongoCollection<Profile> collection = database.getCollection("profiles", Profile.class);
            UpdateResult update_sal = collection.updateOne(Filters.eq("_id", id), Updates.set("phone", phone));
            up_profile = dao.findById(id); 
        } catch (Exception e) {
        	System.err.println("Record Not Updated with id : "+idStr);
            e.printStackTrace();
        }
		request.setAttribute("up_profile", up_profile);
		RequestDispatcher dispatcher = request.getRequestDispatcher("update-success.jsp");
		dispatcher.forward(request, response);
	}

}
