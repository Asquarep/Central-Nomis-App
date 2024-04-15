//router
// import IndexRouters from "./router/index"

//scss
import "./main/webapp/assets/scss/hope-ui.scss";
import "./main/webapp/assets/scss/custom.scss";
import "./main/webapp/assets/scss/dark.scss";
import "./main/webapp/assets/scss/rtl.scss";

import "./main/webapp/assets/scss/customizer.scss"

// Redux Selector / Action
import { useDispatch } from 'react-redux';

// import state selectors
import { setSetting } from "./main/webapp/store/setting/actions";

function App({children}) {
  const dispatch = useDispatch()
  dispatch(setSetting())
  return (
    <div className="App">
      {/* <IndexRouters /> */}
      {children}
      
    </div>
  );
}

export default App;
