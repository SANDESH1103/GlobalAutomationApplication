package com.systemax.selenium.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.systemax.selenium.model.Todo;

//@Service
//public class TodoService {
//	private static List<Todo> todos = new ArrayList<Todo>();
//	private static int todoCount = 4;
// static {
// todos.add(new Todo(1, "sandy", "son", new Date(), false));
// todos.add(new Todo(2, "harsh", "rao", new Date(), false));
// todos.add(new Todo(3, "ram", "Patel", new Date(), false));
// todos.add(new Todo(4, "Parag", "Sanyasi", new Date(), false));
// }
//
// public List<Todo> retrieveTodos(String user) {
// List<Todo> filteredTodos = new ArrayList<Todo>();
// for (Todo todo : todos) {
// if (todo.getUser().equals(user)) {
// filteredTodos.add(todo);
// }
// }
// return filteredTodos;
// }
//}

@Service
public class TodoService {
	private static List<Todo> todos = new ArrayList<Todo>();
	private static int todoCount = 4;

	static {
		todos.add(new Todo(1, "sandy", "son", new Date(), false));
		todos.add(new Todo(2, "harsh", "rao", new Date(), false));
		todos.add(new Todo(3, "ram", "Patel", new Date(), false));
		todos.add(new Todo(4, "Parag", "Sanyasi", new Date(), false));
	}

	public List<Todo> retrieveTodos(String user) {
		List<Todo> filteredTodos = new ArrayList<Todo>();

		for (Todo todo : todos) {
			System.out.println("todo.getUser() => " + todo.getUser());
			System.out.println("user => " + user);

			if (todo.getUser().equals(user)) {
				filteredTodos.add(todo);
			}
		}
		return filteredTodos;
	}
}
