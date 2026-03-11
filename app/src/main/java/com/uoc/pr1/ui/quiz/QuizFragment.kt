package com.uoc.pr1.ui.quiz

import android.content.DialogInterface
import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import com.uoc.pr1.MainActivity
import com.uoc.pr1.R
import com.uoc.pr1.data.DataSource
import com.uoc.pr1.data.model.Item
import com.uoc.pr1.data.model.Seminary

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [QuizFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class QuizFragment : Fragment() {

    val dataSource: DataSource = DataSource.getDataSource(DataSource.DataSourceFactory.Default)
    private var answers: Array<Int>? = null
    private var current_question: Int = 0
    private var fragmentView:View? = null

    private var question: TextView? = null
    private var answer1: TextView? = null
    private var answer2: TextView? = null
    private var answer3: TextView? = null
    private var answer4: TextView? = null
    private var link: TextView? = null
    private var nextButton: Button? = null
    private var prevButton: Button? = null
    private var finishButton: Button? = null



    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null
    public var item: Seminary? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }



    }

    public fun LoadValuesCurrentQuestion()
    {



    }

    fun ClickAnswerLogic(pos:Int)
    {




    }

    public fun ButtonsViewLogic()
    {



    }

    public fun Finish()
    {

    }




    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        var v:View = inflater.inflate(R.layout.fragment_quiz, container, false)
        fragmentView = v


        var v2: ImageView = v.findViewById(R.id.item_image_detail)

        v2.setImageResource(item!!.image!!)

        //BEGIN-CODE-UOC







        //END-CODE-UOC

        ButtonsViewLogic()
        LoadValuesCurrentQuestion()


        return v
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment DetailFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            QuizFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}