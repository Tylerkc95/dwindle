import "./ItemCard.css";

const ItemCard = ({ item, onClick }) => {
  return (
    <div id={`${item.name}-card`} className="item-card" onClick={onClick}>
      <h2>{item.name}</h2>
            <h3>{item.project?.name??""}</h3>
    </div>
  );
};

export default ItemCard;
