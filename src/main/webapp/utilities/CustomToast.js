import Swal from "sweetalert2";

const showToast = (title, status, position='center') => {
  const icon = status === "success" ? "success" : "error";
//   const progressBarColor = status === "success" ? "green" : "red";

  Swal.fire({
    position: position,
    title: title,
    icon: icon,
    showConfirmButton: status === "error",
    // timer: 4000,
    showCloseButton: true,
    timerProgressBar: false,
    // didOpen: (toast) => {
    //   const progressBar = toast.querySelector(".swal2-timer-progress-bar");
    //   if (progressBar) {
    //     progressBar.style.backgroundColor = progressBarColor;
    //   }
    // },
  });
};

export default showToast;
