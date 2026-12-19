import { createContext, useEffect, useState } from "react";
import { User, Item, Project } from "../classes/exports";

export const DataContext = createContext();

export const DataContextProvider = ({ children }) => {
  const [isLoading, setIsLoading] = useState(true);

  const [allItems, setAllItems] = useState(null);
  const [currentItems, setCurrentItems] = useState(null);
  const [allUsers, setAllUsers] = useState(null);
  const [allProjects, setAllProjects] = useState(null);

  const fetchItems = async () => {
    const items = [];

    try {
      const response = await fetch("http://localhost:8080/items");

      if (!response.ok) {
        const errorData = await response.json();
        throw new Error(
          errorData.message || `ERROR - Status ${response.status}`,
        );
      } else {
        const data = await response.json();

        data.forEach((item) => {
          let project = item.project
            ? new Project(item.project.projectId, item.project.name)
            : null;

          let newItem = new Item(
            item.itemId,
            project,
            item.name,
            item.progress,
            item.tag,
            item.action,
            item.description,
          );
          items.push(newItem);
        });
      }
    } catch (error) {
      console.error(error.message);
      throw error
    } finally {
      setAllItems(items);
      setCurrentItems(items);
    }
  };

  const fetchUsers = async () => {
    const users = [];

    try {
      const response = await fetch("http://localhost:8080/users");

      if (!response.ok) {
        const errorData = await response.json();
        throw new Error(
          errorData.message || `ERROR - Status ${response.status}`,
        );
      } else {
        const data = await response.json();

        data.forEach((user) => {
          let items = [];

          user.items.forEach((item) => {
            let project = item.project
              ? new Project(item.project.projectId, item.project.name)
              : null;

            items.push(
              new Item(
                item.itemId,
                project,
                item.name,
                item.progress,
                item.tag,
                item.action,
                item.description,
              ),
            );
          });

          let newUser = new User(user.userId, user.email, user.name, items);
          users.push(newUser);
        });
      }
    } catch (error) {
      console.error(error.message);
    } finally {
      setAllUsers(users);
    }
  };

  const fetchProjects = async () => {
    const projects = [];

    try {
      const response = await fetch("http://localhost:8080/projects");

      if (!response.ok) {
        const errorData = await response.json();
        throw new Error(
          errorData.message || `ERROR - Status ${response.status}`,
        );
      } else {
        const data = await response.json();

        data.forEach((project) => {
          let newProject = new Project(project.projectId, project.name);
          projects.push(newProject);
        });
      }
    } catch (error) {
      console.error(error.message);
    } finally {
      setAllProjects(projects);
    }
  };

  useEffect(() => {
    fetchItems();
    fetchUsers();
    fetchProjects();
  }, []);

  useEffect(() => {
    if (allItems !== null && allUsers !== null && allProjects !== null) {
      setIsLoading(false);
    }
  }, [allItems, allUsers, allProjects]);

  return (
    <DataContext.Provider
      value={{
        isLoading,
        allItems,
        allUsers,
        allProjects,
        currentItems,
        setCurrentItems,
        fetchItems,
        fetchUsers,
        fetchProjects,
      }}
    >
      {children}
    </DataContext.Provider>
  );
};
