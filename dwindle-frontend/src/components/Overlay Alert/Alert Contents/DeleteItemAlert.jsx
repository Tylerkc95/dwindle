import { use } from "react";
import { DataContext } from "../../../context/DataContext";

const DeleteItemAlert = ({
  overlayMenuData,
  setOverlayMenuData,
  setOverlayAlertData,
}) => {
  const currentItem = overlayMenuData.menuItem;

  const { fetchItems, fetchProjects } = use(DataContext);

  const deleteCategory = async (id) => {
    try {
      const response = await fetch(
        `http://localhost:8080/api/categories/delete/${id}`,
        {
          method: "DELETE",
          headers: { Authorization: "Bearer " + auth.token },
        },
      );
      if (!response.ok) {
        const errorData = await response.json();
        throw new Error(
          errorData.message || `ERROR - Status ${response.status}`,
        );
      } else {
        fetchCategories();
      }
    } catch (error) {
      console.error(error.message);
    }
  };

  const deleteItem = async () => {
    try {
      const response = await fetch(
        "http://localhost:8080/items/" + currentItem.itemId,
        {
          method: "DELETE",
          headers: {
            "Content-Type": "application/json",
          },
        },
      );

      if (!response.ok) {
        const errorData = await response.json();
        throw new Error(
          errorData.message || "ERROR: Status " + response.status,
        );
      } else {
        await fetchItems();
        await fetchProjects();
        (setOverlayAlertData((prevData) => ({
          ...prevData,
          alertVisibility: false,
          alertType: "",
          alertItem: "",
        })),
          setOverlayMenuData((prevData) => ({
            ...prevData,
            menuVisibility: false,
            menuType: "",
            menuItem: "",
          })));
      }
    } catch (error) {
      console.error(error.message);
      setOverlayAlertData((prevData) => ({
        ...prevData,
        alertVisibility: true,
        alertType: "error",
        errorMessage: error.message,
      }));
    }
  };

  return (
    <>
      <div className="overlay-backdrop"></div>
      <div className="overlay-alert">
        Are you sure you want to delete {currentItem.name}?
        <div className="overlay-alert-buttons">
          <button
            onClick={() =>
              setOverlayAlertData((prevData) => ({
                ...prevData,
                alertVisibility: false,
              }))
            }
          >
            Cancel
          </button>
          <button onClick={() => deleteItem()}>
            Yes, delete {currentItem.name}
          </button>
        </div>
      </div>
    </>
  );
};

export default DeleteItemAlert;
