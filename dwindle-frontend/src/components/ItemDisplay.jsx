import ItemCard from "./ItemCard";
import "./ItemCard.css";
import "../pages/Dashboard.css";
import { use } from "react";
import { DataContext } from "../context/DataContext.jsx";

const ItemDisplay = ({ setOverlayMenuData, viewBy, displayType }) => {
  const { allItems, allProjects } = use(DataContext);

  const getAttributeValue = (item, attribute) => {
    if (attribute === "project") {
      return item.project?.projectId ?? "";
    }

    return (item[attribute] ?? "").trim().toLowerCase();
  };

  // Creates an array of the unique options for each item attribute (ie project, tag, etc.)
  const listOptions = (attribute) =>
    allItems.reduce((optionsList, item) => {
      const option = getAttributeValue(item, attribute);

      !optionsList.includes(option) && optionsList.push(option);

      return optionsList;
    }, []);

  const getOptionLabel = (option) => {
    if (option === "") {
      return `No ${viewBy} assigned`;
    }

    if (viewBy === "project") {
      return (
        allProjects.find((project) => project.projectId === option)?.name ?? ""
      );
    }

    return option;
  };

  // Small child components used throughout this parent component
  const CardHeader = ({ option }) => {
    return <div className="card-header">{getOptionLabel(option)}</div>;
  };

  const ListHeader = ({ option, onClick }) => {
    return <h3 onClick={onClick}>{getOptionLabel(option)}</h3>;
  };

  const ListItem = ({ item, onClick }) => {
    return (
      <li className="list-item" onClick={onClick}>
        {item.name}
      </li>
    );
  };

  // These variables determine how to display the data; in list form or card form
  const itemContainerClass =
    displayType === "list" ? "list-container" : "card-container";
  const groupContainerClass =
    displayType === "list" ? "list-groupings" : "card-groupings";
  // Using Pascal Case when naming variables allows you to use them as components or custom HTML tags
  const CategoryElement = displayType === "list" ? ListHeader : CardHeader;
  const ItemElement = displayType === "list" ? ListItem : ItemCard;

  if (viewBy === "all-items") {
    return (
      <div key="all-items" className={itemContainerClass}>
        {allItems.map((item, index) => (
          <ItemElement
            key={item.itemId}
            item={item}
            onClick={() =>
              setOverlayMenuData((prevData) => ({
                ...prevData,
                menuVisibility: true,
                menuType: "item-details",
                menuItem: item,
              }))
            }
          >
            {item.name}
          </ItemElement>
        ))}
      </div>
    );
  } else {
    return (
      <div key={viewBy}>
        {listOptions(viewBy).map((option, index) => (
          <div key={option + "-" + index} className={groupContainerClass}>
            <CategoryElement option={option} />
            <ul className={itemContainerClass}>
              {allItems
                .filter((item) => getAttributeValue(item, viewBy) === option)
                .map((item, index) => (
                  <ItemElement
                    key={item.itemId}
                    item={item}
                    onClick={() =>
                      setOverlayMenuData((prevData) => ({
                        ...prevData,
                        menuVisibility: true,
                        menuType: "item-details",
                        menuItem: item,
                      }))
                    }
                  ></ItemElement>
                ))}
            </ul>
          </div>
        ))}
      </div>
    );
  }
};
export default ItemDisplay;
